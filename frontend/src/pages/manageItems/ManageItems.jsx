import React from 'react'
import './ManageItems.css'
import ItemForm from '../../components/Items/ItemForm'
import ItemList from '../../components/Items/ItemList'

const ManageItems = () => {
  return (
    <div>
       <div className="items-container text-light">
          <div className="left-column">
             <ItemForm/>
          </div>
          <div className='right-column'>
              <ItemList/>
          </div>
      </div>
    </div>
  )
}

export default ManageItems
