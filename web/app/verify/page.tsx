export default function VerifyPage() {
  return (
    <div className="flex flex-col items-center justify-center min-h-screen bg-[#0F0E0C] text-[#F0EBE1] p-8 text-center">
      <div className="w-16 h-16 bg-[#7EC550] rounded-full flex items-center justify-center mb-6 animate-bounce">
        <svg xmlns="http://www.w3.org/2000/svg" className="h-10 w-10 text-[#0F0E0C]" fill="none" viewBox="0 0 24 24" stroke="currentColor">
          <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={3} d="M5 13l4 4L19 7" />
        </svg>
      </div>
      <h1 className="text-4xl font-bold tracking-widest text-[#D4A843] mb-4 uppercase">Email Verified!</h1>
      <p className="text-xl text-[#8A7D6A] mb-8 max-w-md">
        Your Lumina Studios account is now active. You can safely close this window.
      </p>
      <div className="bg-[#1A1814] border border-[#2E2A24] rounded-2xl p-6 shadow-2xl">
        <p className="text-[#F0EBE1] font-medium mb-4">What's next?</p>
        <ol className="text-left text-[#8A7D6A] space-y-2">
          <li>1. Return to the Android App</li>
          <li>2. Sign in with your credentials</li>
          <li>3. Start booking your sessions!</li>
        </ol>
      </div>
    </div>
  )
}
