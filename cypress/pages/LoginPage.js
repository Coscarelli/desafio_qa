class LoginPage {
  visit() {
    cy.visit('/login');
  }

  fillUserName(name) {
    cy.get('#userName').type(name);
  }

  fillPassword(pass) {
    cy.get('#password').type(pass);
  }

  submit() {
    cy.get('#login').click();
  }

  assertLoginSuccess(userName) {
    cy.url().should('include', '/profile');
    cy.contains(userName);
  }
}

export default new LoginPage();
