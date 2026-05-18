# TODO - Fix Spring Boot warnings (open-in-view, AuthenticationProvider/UserDetailsService, Mockito agent)

## Step 1
- [x] Understand repo structure and locate relevant Spring/JPA/Security config files.

## Step 2 (Plan approval)
- [ ] Create/confirm edit plan:
  - [ ] Disable `spring.jpa.open-in-view` to remove the `JpaWebConfiguration` warning.
  - [ ] Adjust Spring Security configuration to remove the AuthenticationProvider/UserDetailsService warning.
  - [ ] Configure Mockito agent/instrumentation to remove self-attaching agent warnings.

## Step 3
- [ ] Apply code/config edits.

## Step 4
- [ ] Run `mvn test`.

## Step 5
- [ ] Verify warnings are gone and update TODO status.
