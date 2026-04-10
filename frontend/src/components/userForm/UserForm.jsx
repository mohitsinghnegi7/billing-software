import React from 'react'

const UserForm = () => {
  return (
     <div className='mx-2 mt-2'>
        <div className='row'>
            <div className="card col-md-8 form-container">
                <div className="card-body">
                    <form>
                        <div className="mb-3">
                            <label htmlFor='name' className='form-lable'>Name</label>
                            <input 
                            type='text'
                            name='name'
                            id='name'
                            className='form-control'
                            placeholder='John Doe'/>
                        </div>

                         <div className="mb-3">
                            <label htmlFor='email' className='form-lable'>Email</label>
                            <input 
                            type='email'
                            name='email'
                            id='name'
                            className='form-control'
                            placeholder='your_name@gmail.com'/>
                        </div>
                         
                        <div className="mb-3">
                            <label htmlFor='password' className='form-lable'>Password</label>
                            <input 
                            type='password'
                            name='password'
                            id='name'
                            className='form-control'
                            placeholder='************'/>
                        </div>

                        <button type="submit" className='btn btn-warning w-100'>Save</button>
                    </form>
                </div>
            </div>
        </div>
     
    </div>
  )
}

export default UserForm
