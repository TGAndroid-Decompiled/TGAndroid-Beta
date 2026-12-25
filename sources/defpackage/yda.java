package defpackage;

import androidx.appcompat.widget.SearchView;
public final class yda implements Runnable {
    public final byte a;
    public final SearchView b;

    public yda(SearchView searchView, byte b) {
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
                v93 v93Var = searchView.l0;
                if (v93Var instanceof iyb) {
                    v93Var.b(null);
                    return;
                }
                return;
        }
    }
}
