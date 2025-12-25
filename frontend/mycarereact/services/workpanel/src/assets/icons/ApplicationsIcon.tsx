interface IconProps extends React.SVGProps<SVGSVGElement> {
  color?: string;
  width?: string;
  height?: string;
}
export const ApplicationsIcon = ({
  color = 'currentColor',
  width = '100%',
  height = '100%',
  ...props
}: IconProps) => (
  <svg
    xmlns='http://www.w3.org/2000/svg'
    viewBox='0 0 37 37'
    fill='none'
    width={width}
    height={height}
    {...props}
  >
    <path
      d='M11 12.5H26M11 18.5H26M11 24.5H26M8 5H29C30.6569 5 32 6.34315 32 8V29C32 30.6569 30.6569 32 29 32H8C6.34315 32 5 30.6569 5 29V8C5 6.34315 6.34315 5 8 5Z'
      stroke={color}
      strokeWidth='2.5'
      strokeLinecap='round'
      strokeLinejoin='round'
    />
  </svg>
);

export default ApplicationsIcon;

