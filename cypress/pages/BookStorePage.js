class BookStorePage {
  goTo() {
    cy.contains('Go To Book Store').click();
    cy.url().should('include', '/books');
  }

  selectBookByIndex(index) {
    cy.get('.rt-tr-group').eq(index).click();
  }

  addToCollection() {
    cy.contains('Add To Your Collection').click();
    cy.on('window:confirm', () => true); // confirma alerta
    cy.go('back');
  }
}

export default new BookStorePage();
