package controller;

public abstract class CtrlAbstrato implements ICtrl {
    
    private ICtrl ctrlPai;

    public CtrlAbstrato(ICtrl c) {
        this.ctrlPai = c;
    }

    public ICtrl getCtrlPai() {
        return this.ctrlPai;
    }
}