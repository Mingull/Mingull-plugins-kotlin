package nl.mingull.core.menuKit.exceptions

class MenuManagerNotCreatedException : MenuManagerException {
    constructor() : super("MenuManager has not been created yet")
}
