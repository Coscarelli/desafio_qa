class ProfilePage {
  goTo() {
    cy.contains('Profile').click();
    cy.url().should('include', '/profile');
  }

  validateBooks(min = 2) {
    cy.get('.rt-tr-group').should('have.length.at.least', min);
  }
}

export default new ProfilePage();
