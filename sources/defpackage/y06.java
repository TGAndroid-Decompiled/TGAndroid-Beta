package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public abstract class y06 extends w06 {
    public byte e;

    @Override
    public final int f(RecyclerView recyclerView, fh9 fh9Var) {
        byte b;
        jeb jebVar = (jeb) this;
        if (fh9Var.f == 3) {
            b = 0;
        } else {
            b = jebVar.e;
        }
        return w06.m(b, 0);
    }
}
