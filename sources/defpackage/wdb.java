package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class wdb extends v4f {
    public final StickersActivity b;

    public wdb(StickersActivity stickersActivity) {
        this.b = stickersActivity;
    }

    @Override
    public final void g(juc jucVar, boolean z) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        zz6.e0(i).j2(stickersActivity.getParentActivity(), jucVar, 2, this.b, false, false);
    }

    @Override
    public final void h(juc jucVar) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        zz6.e0(i).j2(stickersActivity.getParentActivity(), jucVar, 0, this.b, false, false);
    }
}
