import { describe, it, expect, beforeEach, vi } from 'vitest'
import { render, screen, fireEvent, waitFor } from '@testing-library/react'
import { BrowserRouter } from 'react-router-dom'
import CategoryManager from './CategoryManager'
import { categoryAPI } from '../api/api'

// Mock the API
vi.mock('../api/api', () => ({
  categoryAPI: {
    getAll: vi.fn(),
    create: vi.fn(),
    update: vi.fn(),
    delete: vi.fn()
  }
}))

describe('CategoryManager Component - Test Scenarios TS-011 to TS-019', () => {
  const mockCategories = [
    { id: 1, name: 'Work', color: '#FF5733', description: 'Work tasks', taskCount: 5 },
    { id: 2, name: 'Personal', color: '#33FF57', description: 'Personal tasks', taskCount: 3 }
  ]

  const mockOnCategoryChange = vi.fn()
  const mockOnCategorySelect = vi.fn()

  beforeEach(() => {
    vi.clearAllMocks()
    categoryAPI.getAll.mockResolvedValue({ data: { categories: mockCategories } })
  })

  it('TS-011: Should successfully create a new category', async () => {
    const mockResponse = {
      data: {
        id: 3,
        name: 'New Category',
        color: '#667eea',
        description: 'New description',
        userId: 1
      }
    }
    
    categoryAPI.create.mockResolvedValue(mockResponse)
    
    render(
      <BrowserRouter>
        <CategoryManager
          categories={mockCategories}
          onCategoryChange={mockOnCategoryChange}
          selectedCategoryId={null}
          onCategorySelect={mockOnCategorySelect}
        />
      </BrowserRouter>
    )
    
    // Click Add Category button
    fireEvent.click(screen.getByText('+ Thêm danh mục'))
    
    // Fill form
    fireEvent.change(screen.getByPlaceholderText('Nhập tên danh mục'), {
      target: { value: 'New Category' }
    })
    fireEvent.change(screen.getByPlaceholderText('#667eea'), {
      target: { value: '#667eea' }
    })
    fireEvent.change(screen.getByPlaceholderText('Nhập mô tả (tùy chọn)'), {
      target: { value: 'New description' }
    })
    
    // Submit form
    fireEvent.click(screen.getByText('Thêm'))
    
    await waitFor(() => {
      expect(categoryAPI.create).toHaveBeenCalledWith({
        name: 'New Category',
        color: '#667eea',
        description: 'New description'
      })
      expect(mockOnCategoryChange).toHaveBeenCalled()
    })
  })

  it('TS-012: Should display error message when creating category with duplicate name', async () => {
    categoryAPI.create.mockRejectedValue({
      response: {
        status: 400,
        data: { error: 'Category name already exists' }
      }
    })
    
    render(
      <BrowserRouter>
        <CategoryManager
          categories={mockCategories}
          onCategoryChange={mockOnCategoryChange}
          selectedCategoryId={null}
          onCategorySelect={mockOnCategorySelect}
        />
      </BrowserRouter>
    )
    
    fireEvent.click(screen.getByText('+ Thêm danh mục'))
    fireEvent.change(screen.getByPlaceholderText('Nhập tên danh mục'), {
      target: { value: 'Work' }
    })
    fireEvent.click(screen.getByText('Thêm'))
    
    await waitFor(() => {
      expect(screen.getByText('Category name already exists')).toBeInTheDocument()
    })
  })

  it('TS-013: Should successfully update an existing category', async () => {
    const mockResponse = {
      data: {
        id: 1,
        name: 'Updated Work',
        color: '#FF0000',
        description: 'Updated description'
      }
    }
    
    categoryAPI.update.mockResolvedValue(mockResponse)
    
    render(
      <BrowserRouter>
        <CategoryManager
          categories={mockCategories}
          onCategoryChange={mockOnCategoryChange}
          selectedCategoryId={null}
          onCategorySelect={mockOnCategorySelect}
        />
      </BrowserRouter>
    )
    
    // Click Edit button on first category
    const editButtons = screen.getAllByText('Sửa')
    fireEvent.click(editButtons[0])
    
    // Update form
    fireEvent.change(screen.getByPlaceholderText('Nhập tên danh mục'), {
      target: { value: 'Updated Work' }
    })
    
    // Submit
    fireEvent.click(screen.getByText('Cập nhật'))
    
    await waitFor(() => {
      expect(categoryAPI.update).toHaveBeenCalledWith(1, expect.objectContaining({
        name: 'Updated Work'
      }))
      expect(mockOnCategoryChange).toHaveBeenCalled()
    })
  })

  it('TS-014: Should successfully delete a category without tasks', async () => {
    const categoriesWithoutTasks = [
      { id: 1, name: 'Empty', color: '#FF5733', taskCount: 0 }
    ]
    
    categoryAPI.delete.mockResolvedValue({ data: { message: 'Category deleted successfully' } })
    
    render(
      <BrowserRouter>
        <CategoryManager
          categories={categoriesWithoutTasks}
          onCategoryChange={mockOnCategoryChange}
          selectedCategoryId={null}
          onCategorySelect={mockOnCategorySelect}
        />
      </BrowserRouter>
    )
    
    // Mock window.confirm
    window.confirm = vi.fn(() => true)
    
    const deleteButton = screen.getByText('Xóa')
    fireEvent.click(deleteButton)
    
    await waitFor(() => {
      expect(categoryAPI.delete).toHaveBeenCalledWith(1)
      expect(mockOnCategoryChange).toHaveBeenCalled()
    })
  })

  it('TS-015: Should prevent deletion of category with tasks assigned', async () => {
    window.alert = vi.fn()
    
    render(
      <BrowserRouter>
        <CategoryManager
          categories={mockCategories}
          onCategoryChange={mockOnCategoryChange}
          selectedCategoryId={null}
          onCategorySelect={mockOnCategorySelect}
        />
      </BrowserRouter>
    )
    
    window.confirm = vi.fn(() => true)
    
    // Try to delete category with tasks (taskCount > 0)
    const deleteButtons = screen.getAllByText('Xóa')
    fireEvent.click(deleteButtons[0]) // Delete Work category with 5 tasks
    
    await waitFor(() => {
      expect(window.alert).toHaveBeenCalledWith(
        'Không thể xóa danh mục có nhiệm vụ. Vui lòng xóa hoặc chuyển các nhiệm vụ trước.'
      )
      expect(categoryAPI.delete).not.toHaveBeenCalled()
    })
  })

  it('TS-019: Should display all categories with task count', () => {
    render(
      <BrowserRouter>
        <CategoryManager
          categories={mockCategories}
          onCategoryChange={mockOnCategoryChange}
          selectedCategoryId={null}
          onCategorySelect={mockOnCategorySelect}
        />
      </BrowserRouter>
    )
    
    expect(screen.getByText('Work')).toBeInTheDocument()
    expect(screen.getByText('(5)')).toBeInTheDocument()
    expect(screen.getByText('Personal')).toBeInTheDocument()
    expect(screen.getByText('(3)')).toBeInTheDocument()
  })

  it('Should allow selecting a category', () => {
    render(
      <BrowserRouter>
        <CategoryManager
          categories={mockCategories}
          onCategoryChange={mockOnCategoryChange}
          selectedCategoryId={null}
          onCategorySelect={mockOnCategorySelect}
        />
      </BrowserRouter>
    )
    
    const workCategory = screen.getByText('Work').closest('.category-item')
    fireEvent.click(workCategory)
    
    expect(mockOnCategorySelect).toHaveBeenCalledWith(1)
  })
})

