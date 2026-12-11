package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class z7a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final Integer b;
    public final e9a c;

    public z7a(e9a e9aVar, Integer num) {
        this.c = e9aVar;
        this.b = num;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float intValue;
        e9a e9aVar = this.c;
        byte b = e9aVar.e1;
        Integer num = this.b;
        if (num == null) {
            intValue = view.getWidth() / 2.0f;
        } else {
            intValue = num.intValue();
        }
        float M = intValue + am.M(20.0f);
        float width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = e9aVar.m();
        Rect rect = this.a;
        if (m) {
            int paddingLeft = (int) ((M - (e9aVar.b1 * M)) + view.getPaddingLeft());
            float A = ah4.A(1.0f, e9aVar.c1, height, view.getPaddingTop());
            rect.set(paddingLeft, (int) ah4.A(1.0f, e9aVar.c1, am.M(b), A), (int) (((width - M) * e9aVar.b1) + view.getPaddingLeft() + M), (int) ah4.A(1.0f, e9aVar.c1, am.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((M - (e9aVar.b1 * M)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width - M) * e9aVar.b1) + view.getPaddingLeft() + M), (int) ((height * e9aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, am.M(12.0f));
    }
}
