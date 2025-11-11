import { describe, it, expect, beforeEach, vi } from 'vitest'
import { render, screen, fireEvent, waitFor } from '@testing-library/react'
import { BrowserRouter } from 'react-router-dom'
import Login from './Login'
import { authAPI } from '../api/api'

// Mock the API
vi.mock('../api/api', () => ({
  authAPI: {
    login: vi.fn()
  }
}))

// Mock useNavigate
const mockNavigate = vi.fn()
vi.mock('react-router-dom', async () => {
  const actual = await vi.importActual('react-router-dom')
  return {
    ...actual,
    useNavigate: () => mockNavigate
  }
})

// Mock useAuth
const mockLogin = vi.fn()
vi.mock('../context/AuthContext', () => ({
  useAuth: () => ({
    login: mockLogin,
    isAuthenticated: false
  })
}))

describe('Login Component - Test Scenarios TS-001, TS-002, TS-003', () => {
  beforeEach(() => {
    vi.clearAllMocks()
  })

  it('TS-001: Should successfully login with valid credentials', async () => {
    const mockResponse = {
      data: {
        token: 'jwt_token_123',
        user: { id: 1, email: 'test@example.com', name: 'Test User' }
      }
    }
    
    authAPI.login.mockResolvedValue(mockResponse)
    
    render(
      <BrowserRouter>
        <Login />
      </BrowserRouter>
    )
    
    fireEvent.change(screen.getByPlaceholderText('Nhập email của bạn'), {
      target: { value: 'test@example.com' }
    })
    fireEvent.change(screen.getByPlaceholderText('Nhập mật khẩu'), {
      target: { value: 'password123' }
    })
    fireEvent.click(screen.getByText('Đăng nhập'))
    
    await waitFor(() => {
      expect(authAPI.login).toHaveBeenCalledWith('test@example.com', 'password123')
      expect(mockLogin).toHaveBeenCalledWith('jwt_token_123', mockResponse.data.user)
      expect(mockNavigate).toHaveBeenCalledWith('/dashboard')
    })
  })

  it('TS-002: Should display error message on failed login with invalid password', async () => {
    authAPI.login.mockRejectedValue({
      response: { status: 401 }
    })
    
    render(
      <BrowserRouter>
        <Login />
      </BrowserRouter>
    )
    
    fireEvent.change(screen.getByPlaceholderText('Nhập email của bạn'), {
      target: { value: 'test@example.com' }
    })
    fireEvent.change(screen.getByPlaceholderText('Nhập mật khẩu'), {
      target: { value: 'wrongpassword' }
    })
    fireEvent.click(screen.getByText('Đăng nhập'))
    
    await waitFor(() => {
      expect(screen.getByText('Email hoặc mật khẩu không đúng')).toBeInTheDocument()
    })
  })

  it('TS-003: Should display error message on failed login with non-existent email', async () => {
    authAPI.login.mockRejectedValue({
      response: { status: 401 }
    })
    
    render(
      <BrowserRouter>
        <Login />
      </BrowserRouter>
    )
    
    fireEvent.change(screen.getByPlaceholderText('Nhập email của bạn'), {
      target: { value: 'nonexistent@example.com' }
    })
    fireEvent.change(screen.getByPlaceholderText('Nhập mật khẩu'), {
      target: { value: 'password123' }
    })
    fireEvent.click(screen.getByText('Đăng nhập'))
    
    await waitFor(() => {
      expect(screen.getByText('Email hoặc mật khẩu không đúng')).toBeInTheDocument()
    })
  })
})

