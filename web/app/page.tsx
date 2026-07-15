import { createClient } from '@/utils/supabase/server'
import { cookies } from 'next/headers'

export default async function Page() {
  const cookieStore = await cookies()
  const supabase = createClient(cookieStore)

  const { data: todos } = await supabase.from('todos').select()

  return (
    <div className="flex flex-col items-center justify-center min-h-screen bg-[#0F0E0C] text-[#F0EBE1] p-8">
      <h1 className="text-4xl font-bold tracking-widest text-[#D4A843] mb-8">LUMINA STUDIOS DASHBOARD</h1>
      <div className="w-full max-w-2xl bg-[#1A1814] border border-[#2E2A24] rounded-2xl p-6">
        <h2 className="text-xl font-semibold mb-4 text-[#8A7D6A]">Studio Tasks</h2>
        <ul className="space-y-3">
          {todos?.map((todo) => (
            <li key={todo.id} className="p-4 bg-[#1E1C18] border border-[#2E2A24] rounded-lg">
              {todo.name}
            </li>
          ))}
          {(!todos || todos.length === 0) && (
            <li className="text-center py-8 text-[#8A7D6A] italic">No active tasks found in the studio.</li>
          )}
        </ul>
      </div>
    </div>
  )
}
