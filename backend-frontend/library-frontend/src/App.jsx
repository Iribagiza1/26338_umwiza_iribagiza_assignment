import './App.css'
import { BrowserRouter, Routes, Route, Navigate, Outlet } from 'react-router'
import LibraryHeader from './component/LibraryHeader'
import LibraryMain from './component/LibraryMain'
import LibraryLogin from './component/LibraryLogin'
import Office from './component/Office'
import OfficeList from './component/OfficeList'

function MenuLayout() {
  return (
    <>
      <LibraryHeader />
      <div className="Main container">
        <Outlet />
      </div>
    </>
  )
}

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<Navigate to="/login" />} />
        <Route path="/login" element={<LibraryLogin />} />

        <Route element={<MenuLayout />}>
          <Route path="/main" element={<LibraryMain />} />
          <Route
            path="/office"
            element={
              <>
                <Office />
                <OfficeList />
              </>
            }
          />
        </Route>
      </Routes>
    </BrowserRouter>
  )
}

export default App