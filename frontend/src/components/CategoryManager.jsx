import React, { useState, useEffect } from 'react'
import { categoryAPI } from '../api/api'
import './CategoryManager.css'

const CategoryManager = ({ categories, onCategoryChange, selectedCategoryId, onCategorySelect }) => {
  const [showForm, setShowForm] = useState(false)
  const [editingCategory, setEditingCategory] = useState(null)
  const [formData, setFormData] = useState({ name: '', color: '#667eea', description: '' })
  const [error, setError] = useState('')

  useEffect(() => {
    if (editingCategory) {
      setFormData({
        name: editingCategory.name,
        color: editingCategory.color || '#667eea',
        description: editingCategory.description || ''
      })
    } else {
      setFormData({ name: '', color: '#667eea', description: '' })
    }
  }, [editingCategory])

  const handleSubmit = async (e) => {
    e.preventDefault()
    setError('')

    try {
      if (editingCategory) {
        await categoryAPI.update(editingCategory.id, formData)
      } else {
        await categoryAPI.create(formData)
      }
      setShowForm(false)
      setEditingCategory(null)
      setFormData({ name: '', color: '#667eea', description: '' })
      onCategoryChange()
    } catch (err) {
      setError(err.response?.data?.error || 'Đã xảy ra lỗi')
    }
  }

  const handleDelete = async (id, taskCount) => {
    if (taskCount > 0) {
      alert('Không thể xóa danh mục có nhiệm vụ. Vui lòng xóa hoặc chuyển các nhiệm vụ trước.')
      return
    }

    if (!window.confirm('Bạn có chắc chắn muốn xóa danh mục này?')) {
      return
    }

    try {
      await categoryAPI.delete(id)
      onCategoryChange()
      if (selectedCategoryId === id) {
        onCategorySelect(null)
      }
    } catch (err) {
      setError(err.response?.data?.error || 'Không thể xóa danh mục')
    }
  }

  const handleEdit = (category) => {
    setEditingCategory(category)
    setShowForm(true)
  }

  const cancelForm = () => {
    setShowForm(false)
    setEditingCategory(null)
    setFormData({ name: '', color: '#667eea', description: '' })
  }

  return (
    <div className="category-manager">
      <div className="category-header">
        <h3>Danh mục</h3>
        <button
          onClick={() => {
            setShowForm(true)
            setEditingCategory(null)
          }}
          className="add-category-button"
        >
          + Thêm danh mục
        </button>
      </div>

      {showForm && (
        <div className="category-form-card">
          <h4>{editingCategory ? 'Chỉnh sửa danh mục' : 'Thêm danh mục mới'}</h4>
          <form onSubmit={handleSubmit}>
            <div className="form-group">
              <label>Tên danh mục *</label>
              <input
                type="text"
                value={formData.name}
                onChange={(e) => setFormData({ ...formData, name: e.target.value })}
                required
                maxLength={50}
                placeholder="Nhập tên danh mục"
              />
            </div>
            <div className="form-group">
              <label>Màu sắc</label>
              <div className="color-input-group">
                <input
                  type="color"
                  value={formData.color}
                  onChange={(e) => setFormData({ ...formData, color: e.target.value })}
                />
                <input
                  type="text"
                  value={formData.color}
                  onChange={(e) => setFormData({ ...formData, color: e.target.value })}
                  placeholder="#667eea"
                  pattern="^#[0-9A-Fa-f]{6}$"
                />
              </div>
            </div>
            <div className="form-group">
              <label>Mô tả</label>
              <textarea
                value={formData.description}
                onChange={(e) => setFormData({ ...formData, description: e.target.value })}
                maxLength={200}
                rows={3}
                placeholder="Nhập mô tả (tùy chọn)"
              />
            </div>
            {error && <div className="error-message">{error}</div>}
            <div className="form-actions">
              <button type="submit" className="save-button">
                {editingCategory ? 'Cập nhật' : 'Thêm'}
              </button>
              <button type="button" onClick={cancelForm} className="cancel-button">
                Hủy
              </button>
            </div>
          </form>
        </div>
      )}

      <div className="category-list">
        <div
          className={`category-item ${selectedCategoryId === null ? 'active' : ''}`}
          onClick={() => onCategorySelect(null)}
        >
          <div className="category-color" style={{ backgroundColor: '#667eea' }}></div>
          <span className="category-name">Tất cả</span>
          <span className="category-count">({categories.reduce((sum, cat) => sum + (cat.taskCount || 0), 0)})</span>
        </div>
        {categories.map((category) => (
          <div
            key={category.id}
            className={`category-item ${selectedCategoryId === category.id ? 'active' : ''}`}
            onClick={() => onCategorySelect(category.id)}
          >
            <div className="category-color" style={{ backgroundColor: category.color || '#667eea' }}></div>
            <span className="category-name">{category.name}</span>
            <span className="category-count">({category.taskCount || 0})</span>
            <div className="category-actions">
              <button
                onClick={(e) => {
                  e.stopPropagation()
                  handleEdit(category)
                }}
                className="edit-category-button"
              >
                Sửa
              </button>
              <button
                onClick={(e) => {
                  e.stopPropagation()
                  handleDelete(category.id, category.taskCount || 0)
                }}
                className="delete-category-button"
              >
                Xóa
              </button>
            </div>
          </div>
        ))}
      </div>
    </div>
  )
}

export default CategoryManager

