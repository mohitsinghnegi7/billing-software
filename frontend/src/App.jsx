import { Route, Routes } from 'react-router-dom'
import './App.css'
import MenuBar from './components/menuBar/MenuBar'
import Dashboard from './pages/dashboard/Dashboard.jsx'
import ManageCategory from './pages/manageCategory/ManageCategory.jsx'
import ManageItems from './pages/manageItems/ManageItems.jsx'
import ManageUsers from './pages/manageUsers/ManageUsers.jsx'
import Explore from './pages/explore/Explore.jsx'

function App() {
 

  return (
   <div>

   <MenuBar/>
   <Routes>
    <Route path='/dashboard' element={<Dashboard/>}></Route>
    <Route path='/category' element={<ManageCategory/>}></Route>
    <Route path='/explore' element={<Explore/>}></Route>
    <Route path='/users' element={<ManageUsers/>}></Route>
    <Route path='/items' element={<ManageItems/>}></Route>
    <Route path='/' element={<Dashboard/>}></Route>
   </Routes>

  </div>
   )
}

export default App
