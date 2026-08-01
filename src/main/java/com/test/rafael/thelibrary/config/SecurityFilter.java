@Component
@RequiredArgsConstructor
public class SecurityFilter extends OncePerRequestFilter{
    private final TokenService tokenService;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
    FilterChain filterChain) throw String authorizationHeader = request.getHeader("Authorization");
    if(StringIsNotEmpty(authorizationHeader) && authorizationHeader.startsWith("Bearer")){
        String token = authorizationHeader.substring("Bearer".length());
        Optional(JWTUserData) optJWTUserData = tokenService.verifyUserToken(token);
        if(optJWTUserData.IsPresent()){
            JWTUserData userData = optJWTUserData.get();
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(userData);
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        }
       filterChain.doFilter(request,response);
       } else {
        filterChain.doFilter(request,response);
       }
}