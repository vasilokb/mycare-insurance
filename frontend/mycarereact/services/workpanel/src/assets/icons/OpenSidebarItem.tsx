interface IconProps extends React.SVGProps<SVGSVGElement> {
  color?: string;
  width?: string;
  height?: string;
}
export const OpenSidebarItem = ({
  color = 'currentColor',
  width = '100%',
  height = '100%',
  ...props
}: IconProps) => (
  <svg
    xmlns='http://www.w3.org/2000/svg'
    viewBox='0 0 36 37'
    fill='none'
    width={width}
    height={height}
    {...props}
  >
    <path
      d='M4.5 9.5H31.5M4.5 18.5H31.5M4.5 27.5H31.5'
      stroke='#606A7D'
      strokeWidth='2.5'
      strokeLinecap='round'
      strokeLinejoin='round'
    />
  </svg>
);

export default OpenSidebarItem;

