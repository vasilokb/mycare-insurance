<#import "template.ftl" as layout>
<#import "password-commons.ftl" as passwordCommons>
<@layout.registrationLayout displayMessage=false; section>
    <#if section = "header">
        ${msg("updatePasswordTitle")}
    <#elseif section = "form">
      <div class="reset-password-container">
        <form action="${url.loginAction}" method="post">
          <div class="form-group">
            <input type="password"
                   pattern="(?=.*\d)(?=.*[a-z])(?=.*[#?!@$%^&*-_])(?=.*[A-Z]).{8,}"
                   placeholder=" " id="password-new" name="password-new" class="form-input" required autofocus>


            <button class="show-button" type="button" aria-label="${msg('showPassword')}"
                    aria-controls="password-new"  data-password-toggle
                    data-icon-show="fas fa-eye" data-icon-hide="fas fa-eye-slash"
                    data-label-show="${msg('showPassword')}" data-label-hide="${msg('hidePassword')}">
              <i class="fas fa-eye" style="color: gray" aria-hidden="true"></i>
            </button>
            <label for="password-new" class="input-label">${msg('password')}</label>

            <div id="password-strength" class="password-strength-meter">
              <div class="strength-bar"></div>
            </div>
            <div id="password-requirements" class="password-requirements">
              <ul>
                <li class="req-length">${msg("passwordMinLength", 8)}</li>
                <li class="req-uppercase">${msg("passwordUppercase")}</li>
                <li class="req-digit">${msg("passwordDigit")}</li>
                <li class="req-symbol">${msg("passwordSymbol")}</li>
              </ul>
            </div>
          </div>

          <div class="form-group">
            <input type="password" id="password-confirm" name="password-confirm" placeholder=" "
                   class="form-input error" required>
            <button class="show-button" type="button" aria-label="${msg('showPassword')}"
                    aria-controls="password-confirm"  data-password-toggle
                    data-icon-show="fas fa-eye" data-icon-hide="fas fa-eye-slash"
                    data-label-show="${msg('showPassword')}" data-label-hide="${msg('hidePassword')}">
              <i class="fas fa-eye" style="color: gray" aria-hidden="true"></i>
            </button>
            <div id="password-match" class="password-match-status error">${msg("passwordNotMatch")}</div>
            <label for="password-confirm" id="password-confirm-label" class="input-label error" >${msg('repeatPassword')}</label>
          </div>

          <button type="submit" class="submit-btn">Поменять пароль</button>
        </form>
      </div>
      <script src="${url.resourcesPath}/js/password-validation.js"></script>
      <script type="module" src="${url.resourcesPath}/js/passwordVisibility.js"></script>
    </#if>
</@layout.registrationLayout>