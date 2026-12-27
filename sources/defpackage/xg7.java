package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class xg7 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final c57 d;

    public xg7(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new c57(this, (byte) 5);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        c57 c57Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            e38.f(i).e.remove(c57Var);
            e38.f(i).d(c57Var);
        } else if (!arrayList.isEmpty() && getVisibility() != 0) {
            e38.f(i).e.remove(c57Var);
            setVisibility(0);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((wg7) arrayList.get(i)).a(canvas);
            }
        }
    }
}
