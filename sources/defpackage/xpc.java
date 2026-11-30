package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class xpc extends FrameLayout {
    public final bmc a;
    public wpc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public xpc(Activity activity, bmc bmcVar) {
        super(activity);
        this.a = bmcVar;
        setWillNotDraw(true);
        wpc wpcVar = new wpc(activity, bmcVar);
        this.b = wpcVar;
        addView(wpcVar, que.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, que.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, que.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new j49(2131623946, i, i, true, null);
        this.b.b = new j49(2131623946, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        wpc wpcVar = new wpc(getContext(), this.a);
        if (i == 2131623963) {
            j49 j49Var = new j49(i, i2, i2, true, null);
            wpcVar.c = j49Var;
            j49Var.M(wpcVar);
        } else {
            wpcVar.a = new j49(i, i2, i2, true, null);
            j49 j49Var2 = new j49(i, i2, i2, true, null);
            wpcVar.b = j49Var2;
            j49Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        wpcVar.a(i3, z, false);
        wpcVar.setAlpha(0.0f);
        wpcVar.setOnBtnClickedListener(this.b.y);
        addView(wpcVar, que.a(53.5f, 53.5f, 1));
        wpc wpcVar2 = this.b;
        this.b = wpcVar;
        wpcVar.animate().alpha(1.0f).setDuration(250L).start();
        wpcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new xf8((Object) this, (Object) wpcVar2, (byte) 24)).start();
    }

    public final void c(int i) {
        this.b.a = new j49(2131624202, i, i, true, null);
        this.b.b = new j49(2131624202, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void d(int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xpc.d(int, boolean, boolean):void");
    }

    public void setOnBtnClickedListener(vpc vpcVar) {
        this.b.setOnBtnClickedListener(vpcVar);
    }
}
