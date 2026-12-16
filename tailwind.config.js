/** @type {import('tailwindcss').Config} */
module.exports = {
  content: [
    './src/**/*.{html,js,cljs,cljc}',
    './public/index.html',
  ],
  darkMode: 'class',
  theme: {
    extend: {
      fontFamily: {
        sans: ['Karla', 'ui-sans-serif', 'system-ui', '-apple-system', 'sans-serif'],
        serif: ['"Bricolage Grotesque"', 'ui-sans-serif', 'system-ui', 'sans-serif'],
        mono: ['"IBM Plex Mono"', 'ui-monospace', 'SFMono-Regular', 'Menlo', 'monospace'],
      },
      colors: {
        paper: '#F6F5F0',
        ink: '#151513',
        charcoal: '#0E0E0D',
        cream: '#ECEAE3',
        vermilion: {
          light: '#B8432E',
          dark: '#D96B52',
        },
      },
    },
  },
  plugins: [],
}
