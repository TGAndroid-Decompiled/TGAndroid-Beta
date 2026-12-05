package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class wuc extends FrameLayout {
    public final brc a;
    public vuc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public wuc(Activity activity, brc brcVar) {
        super(activity);
        this.a = brcVar;
        setWillNotDraw(true);
        vuc vucVar = new vuc(activity, brcVar);
        this.b = vucVar;
        addView(vucVar, j0f.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, j0f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, j0f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new u89(2131623946, i, i, true, null);
        this.b.b = new u89(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        vuc vucVar = new vuc(getContext(), this.a);
        if (i == 2131623963) {
            u89 u89Var = new u89(i, i2, i2, true, null);
            vucVar.c = u89Var;
            u89Var.N(vucVar);
        } else {
            vucVar.a = new u89(i, i2, i2, true, null);
            u89 u89Var2 = new u89(i, i2, i2, true, null);
            vucVar.b = u89Var2;
            u89Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        vucVar.a(i3, z, false);
        vucVar.setAlpha(0.0f);
        vucVar.setOnBtnClickedListener(this.b.y);
        addView(vucVar, j0f.a(53.5f, 53.5f, 1));
        vuc vucVar2 = this.b;
        this.b = vucVar;
        vucVar.animate().alpha(1.0f).setDuration(250L).start();
        vucVar2.animate().alpha(0.0f).setDuration(250L).setListener(new ik8((Object) this, (Object) vucVar2, (byte) 24)).start();
    }

    public final void c(int i) {
        this.b.a = new u89(2131624202, i, i, true, null);
        this.b.b = new u89(2131624202, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wuc.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(uuc uucVar) {
        this.b.setOnBtnClickedListener(uucVar);
    }
}
