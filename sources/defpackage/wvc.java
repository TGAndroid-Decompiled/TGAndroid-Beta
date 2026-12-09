package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class wvc extends FrameLayout {
    public final bsc a;
    public vvc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public wvc(Activity activity, bsc bscVar) {
        super(activity);
        this.a = bscVar;
        setWillNotDraw(true);
        vvc vvcVar = new vvc(activity, bscVar);
        this.b = vvcVar;
        addView(vvcVar, k1f.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, k1f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, k1f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new ia9(2131623946, i, i, true, null);
        this.b.b = new ia9(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        vvc vvcVar = new vvc(getContext(), this.a);
        if (i == 2131623963) {
            ia9 ia9Var = new ia9(i, i2, i2, true, null);
            vvcVar.c = ia9Var;
            ia9Var.N(vvcVar);
        } else {
            vvcVar.a = new ia9(i, i2, i2, true, null);
            ia9 ia9Var2 = new ia9(i, i2, i2, true, null);
            vvcVar.b = ia9Var2;
            ia9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        vvcVar.a(i3, z, false);
        vvcVar.setAlpha(0.0f);
        vvcVar.setOnBtnClickedListener(this.b.y);
        addView(vvcVar, k1f.a(53.5f, 53.5f, 1));
        vvc vvcVar2 = this.b;
        this.b = vvcVar;
        vvcVar.animate().alpha(1.0f).setDuration(250L).start();
        vvcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new qj8((Object) this, (Object) vvcVar2, (byte) 25)).start();
    }

    public final void c(int i) {
        this.b.a = new ia9(2131624203, i, i, true, null);
        this.b.b = new ia9(2131624203, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wvc.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(uvc uvcVar) {
        this.b.setOnBtnClickedListener(uvcVar);
    }
}
