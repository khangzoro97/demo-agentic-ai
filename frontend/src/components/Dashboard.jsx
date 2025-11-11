import React, { useState, useEffect } from 'react'
import { useAuth } from '../context/AuthContext'
import { taskAPI, categoryAPI } from '../api/api'
import CategoryManager from './CategoryManager'
import './Dashboard.css'

const Dashboard = () => {
  const { user, logout } = useAuth()
  const [tasks, setTasks] = useState([])
  const [categories, setCategories] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')
  const [showAddForm, setShowAddForm] = useState(false)
  const [editingTask, setEditingTask] = useState(null)
  const [selectedCategoryId, setSelectedCategoryId] = useState(null)
  const [formData, setFormData] = useState({ title: '', description: '', completed: false, categoryId: null })

  useEffect(() => {
    loadCategories()
    loadTasks()
  }, [])

  useEffect(() => {
    loadTasks()
  }, [selectedCategoryId])

  const loadCategories = async () => {
    try {
      const response = await categoryAPI.getAll()
      setCategories(response.data.categories || [])
    } catch (err) {
      console.error('Không thể tải danh mục')
    }
  }

  const loadTasks = async () => {
    try {
      setLoading(true)
      const response = await taskAPI.getAll(selectedCategoryId)
      setTasks(response.data.tasks || [])
    } catch (err) {
      setError('Không thể tải danh sách nhiệm vụ')
    } finally {
      setLoading(false)
    }
  }

  const handleSubmit = async (e) => {
    e.preventDefault()
    setError('')

    try {
      if (editingTask) {
        await taskAPI.update(editingTask.id, formData)
      } else {
        await taskAPI.create(formData)
      }
      setShowAddForm(false)
      setEditingTask(null)
      setFormData({ title: '', description: '', completed: false, categoryId: null })
      loadTasks()
    } catch (err) {
      setError(err.response?.data?.error || 'Đã xảy ra lỗi')
    }
  }

  const handleEdit = (task) => {
    setEditingTask(task)
    setFormData({
      title: task.title,
      description: task.description || '',
      completed: task.completed,
      categoryId: task.categoryId || null
    })
    setShowAddForm(true)
  }

  const handleDelete = async (id) => {
    if (!window.confirm('Bạn có chắc chắn muốn xóa nhiệm vụ này?')) {
      return
    }

    try {
      await taskAPI.delete(id)
      loadTasks()
    } catch (err) {
      setError('Không thể xóa nhiệm vụ')
    }
  }

  const handleToggleComplete = async (task) => {
    try {
      await taskAPI.update(task.id, { ...task, completed: !task.completed })
      loadTasks()
    } catch (err) {
      setError('Không thể cập nhật nhiệm vụ')
    }
  }

  const cancelForm = () => {
    setShowAddForm(false)
    setEditingTask(null)
    setFormData({ title: '', description: '', completed: false, categoryId: null })
  }

  return (
    <div className="dashboard">
      <div className="dashboard-header">
        <div>
          <h1>Quản lý Nhiệm vụ</h1>
          <p>Xin chào, {user?.name}!</p>
        </div>
        <button onClick={logout} className="logout-button">
          Đăng xuất
        </button>
      </div>

      <div className="dashboard-content">
        {error && <div className="error-message">{error}</div>}

        <CategoryManager
          categories={categories}
          onCategoryChange={loadCategories}
          selectedCategoryId={selectedCategoryId}
          onCategorySelect={setSelectedCategoryId}
        />

        <div className="tasks-header">
          <h2>Danh sách nhiệm vụ</h2>
          <button
            onClick={() => {
              setShowAddForm(true)
              setEditingTask(null)
              setFormData({ title: '', description: '', completed: false, categoryId: selectedCategoryId })
            }}
            className="add-button"
          >
            + Thêm nhiệm vụ
          </button>
        </div>

        {showAddForm && (
          <div className="task-form-card">
            <h3>{editingTask ? 'Chỉnh sửa nhiệm vụ' : 'Thêm nhiệm vụ mới'}</h3>
            <form onSubmit={handleSubmit}>
              <div className="form-group">
                <label>Tiêu đề *</label>
                <input
                  type="text"
                  value={formData.title}
                  onChange={(e) => setFormData({ ...formData, title: e.target.value })}
                  required
                  maxLength={200}
                  placeholder="Nhập tiêu đề nhiệm vụ"
                />
              </div>
              <div className="form-group">
                <label>Mô tả</label>
                <textarea
                  value={formData.description}
                  onChange={(e) => setFormData({ ...formData, description: e.target.value })}
                  maxLength={1000}
                  rows={4}
                  placeholder="Nhập mô tả (tùy chọn)"
                />
              </div>
              <div className="form-group">
                <label>Danh mục</label>
                <select
                  value={formData.categoryId || ''}
                  onChange={(e) => setFormData({ ...formData, categoryId: e.target.value ? Number(e.target.value) : null })}
                >
                  <option value="">Không có danh mục</option>
                  {categories.map((category) => (
                    <option key={category.id} value={category.id}>
                      {category.name}
                    </option>
                  ))}
                </select>
              </div>
              <div className="form-group">
                <label>
                  <input
                    type="checkbox"
                    checked={formData.completed}
                    onChange={(e) => setFormData({ ...formData, completed: e.target.checked })}
                  />
                  Đã hoàn thành
                </label>
              </div>
              <div className="form-actions">
                <button type="submit" className="save-button">
                  {editingTask ? 'Cập nhật' : 'Thêm'}
                </button>
                <button type="button" onClick={cancelForm} className="cancel-button">
                  Hủy
                </button>
              </div>
            </form>
          </div>
        )}

        {loading ? (
          <div className="loading">Đang tải...</div>
        ) : tasks.length === 0 ? (
          <div className="empty-state">
            <p>Chưa có nhiệm vụ nào. Hãy thêm nhiệm vụ đầu tiên của bạn!</p>
          </div>
        ) : (
          <div className="tasks-list">
            {tasks.map((task) => (
              <div key={task.id} className={`task-card ${task.completed ? 'completed' : ''}`}>
                <div className="task-header">
                  <label className="task-checkbox">
                    <input
                      type="checkbox"
                      checked={task.completed}
                      onChange={() => handleToggleComplete(task)}
                    />
                    <span className="task-title">{task.title}</span>
                  </label>
                  <div className="task-actions">
                    <button onClick={() => handleEdit(task)} className="edit-button">
                      Sửa
                    </button>
                    <button onClick={() => handleDelete(task.id)} className="delete-button">
                      Xóa
                    </button>
                  </div>
                </div>
                {task.description && (
                  <p className="task-description">{task.description}</p>
                )}
                {task.category && (
                  <div className="task-category">
                    <span
                      className="category-badge"
                      style={{ backgroundColor: task.category.color || '#667eea' }}
                    >
                      {task.category.name}
                    </span>
                  </div>
                )}
                <div className="task-footer">
                  <span className="task-date">
                    Tạo: {new Date(task.createdAt).toLocaleString('vi-VN')}
                  </span>
                  {task.updatedAt !== task.createdAt && (
                    <span className="task-date">
                      Cập nhật: {new Date(task.updatedAt).toLocaleString('vi-VN')}
                    </span>
                  )}
                </div>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  )
}

export default Dashboard

