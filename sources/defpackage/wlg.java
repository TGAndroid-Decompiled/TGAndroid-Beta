package defpackage;

import java.util.Iterator;
public final class wlg extends ajg {
    public final transient gmg h;
    public final transient amg n;

    public wlg(gmg gmgVar, amg amgVar) {
        super((byte) 1);
        this.h = gmgVar;
        this.n = amgVar;
    }

    @Override
    public final int c(Object[] objArr) {
        return this.n.c(objArr);
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.h.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.n.listIterator(0);
    }

    @Override
    public final int size() {
        this.h.getClass();
        return 1;
    }
}
