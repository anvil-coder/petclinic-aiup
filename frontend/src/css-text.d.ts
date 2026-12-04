/** A stylesheet imported as its text (`with { loader: 'text' }`), as the shell's spec reads public/theme.css. */
declare module '*.css' {
  const text: string;
  export default text;
}

/** The page imported as its text, as the shell's spec reads the stylesheet links of src/index.html. */
declare module '*.html' {
  const text: string;
  export default text;
}
