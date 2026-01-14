import { describe, it, expect, beforeEach, vi } from 'vitest'
import { render, screen, fireEvent, waitFor } from '@testing-library/react'
import { BrowserRouter } from 'react-router-dom'
import Register from './Register'
import { authAPI } from '../api/api'

// Mock the API
vi.mock('../api/api', () => ({
  authAPI: {
    register: vi.fn()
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

describe('Register Component - Test Scenarios TS-004, TS-005', () => {
  beforeEach(() => {
    vi.clearAllMocks()
  })

  it('TS-004: Should successfully register a new user', async () => {
    const mockResponse = {
      data: {
        token: 'jwt_token_123',
        user: { id: 1, email: 'new@example.com', name: 'New User' }
      }
    }
    
    authAPI.register.mockResolvedValue(mockResponse)
    
    render(
      <BrowserRouter>
        <Register />
      </BrowserRouter>
    )
    
    fireEvent.change(screen.getByPlaceholderText('Nhập tên của bạn'), {
      target: { value: 'New User' }
    })
    fireEvent.change(screen.getByPlaceholderText('Nhập email của bạn'), {
      target: { value: 'new@example.com' }
    })
    fireEvent.change(screen.getByPlaceholderText('Mật khẩu tối thiểu 8 ký tự'), {
      target: { value: 'password123' }
    })
    fireEvent.click(screen.getByText('Đăng ký'))
    
    await waitFor(() => {
      expect(authAPI.register).toHaveBeenCalledWith('new@example.com', 'password123', 'New User')
      expect(mockLogin).toHaveBeenCalledWith('jwt_token_123', mockResponse.data.user)
      expect(mockNavigate).toHaveBeenCalledWith('/dashboard')
    })
  })

  it('TS-005: Should display error message when email already exists', async () => {
    authAPI.register.mockRejectedValue({
      response: { 
        status: 400,
        data: { error: 'Email already exists' }
      }
    })
    
    render(
      <BrowserRouter>
        <Register />
      </BrowserRouter>
    )
    
    fireEvent.change(screen.getByPlaceholderText('Nhập tên của bạn'), {
      target: { value: 'User' }
    })
    fireEvent.change(screen.getByPlaceholderText('Nhập email của bạn'), {
      target: { value: 'existing@example.com' }
    })
    fireEvent.change(screen.getByPlaceholderText('Mật khẩu tối thiểu 8 ký tự'), {
      target: { value: 'password123' }
    })
    fireEvent.click(screen.getByText('Đăng ký'))
    
    await waitFor(() => {
      expect(screen.getByText('Email already exists')).toBeInTheDocument()
    })
  })
})

