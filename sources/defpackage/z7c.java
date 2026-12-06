package defpackage;

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
public final class z7c extends ue9 {
    public final int a;
    public final long b;
    public final f8c c;

    public z7c(f8c f8cVar, int i, long j) {
        this.c = f8cVar;
        this.a = i;
        this.b = j;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            ul.v1(editText);
            editText.clearFocus();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        f8c f8cVar = this.c;
        f8cVar.o();
        l96 l96Var = (l96) recyclerView.getLayoutManager();
        if (l96Var != null && l96Var.M0() >= f8cVar.s.c.size() - 3) {
            if (f8cVar.i()) {
                f8cVar.j();
                return;
            }
            boolean z = f8cVar.d;
            int i3 = this.a;
            if (z) {
                qh7.s1(i3).F1().g(false);
                return;
            }
            l6c l6cVar = qh7.s1(i3).j4;
            long j = -this.b;
            if (!l6cVar.e(j)) {
                l6cVar.o(j);
            }
        }
    }
}
