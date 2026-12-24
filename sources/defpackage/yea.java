package defpackage;

import androidx.appcompat.widget.SearchView;
public final class yea implements Runnable {
    public final byte a;
    public final SearchView b;

    public yea(SearchView searchView, byte b) {
        this.a = b;
        this.b = searchView;
    }

    @Override
    public final void run() {
        byte b = this.a;
        SearchView searchView = this.b;
        switch (b) {
            case 0:
                searchView.r();
                return;
            default:
                x93 x93Var = searchView.l0;
                if (x93Var instanceof pzb) {
                    x93Var.b(null);
                    return;
                }
                return;
        }
    }
}
