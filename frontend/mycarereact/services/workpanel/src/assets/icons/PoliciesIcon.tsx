interface IconProps extends React.SVGProps<SVGSVGElement> {
  color?: string;
  width?: string;
  height?: string;
}
export const PoliciesIcon = ({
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
      d='M13.5 18.5007H22.5M18 14.0007V23.0007M30 20.0007C30 27.5007 24.75 31.2507 18.51 33.4257C18.1832 33.5364 17.8283 33.5311 17.505 33.4107C11.25 31.2507 6 27.5007 6 20.0007V9.50067C6 9.10285 6.15804 8.72132 6.43934 8.44001C6.72064 8.15871 7.10218 8.00067 7.5 8.00067C10.5 8.00067 14.25 6.20067 16.86 3.92067C17.1778 3.64917 17.582 3.5 18 3.5C18.418 3.5 18.8222 3.64917 19.14 3.92067C21.765 6.21567 25.5 8.00067 28.5 8.00067C28.8978 8.00067 29.2794 8.15871 29.5607 8.44001C29.842 8.72132 30 9.10285 30 9.50067V20.0007Z'
      stroke={color}
      strokeWidth='2.5'
      strokeLinecap='round'
      strokeLinejoin='round'
    />
  </svg>
);

export default PoliciesIcon;

