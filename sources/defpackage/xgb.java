package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class xgb extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        j2d j2dVar;
        boolean z2;
        float f;
        float f2;
        float f3;
        float f4;
        String str;
        ygb ygbVar = (ygb) view;
        Object obj = d3fVar.H;
        if (obj instanceof j2d) {
            j2dVar = (j2d) obj;
        } else {
            j2dVar = null;
        }
        View.OnClickListener onClickListener = d3fVar.E;
        vo voVar = ygbVar.e;
        ImageView imageView = ygbVar.b;
        ImageView imageView2 = ygbVar.c;
        if (j2dVar != null && !(j2dVar instanceof p2d)) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f5 = 0.0f;
        float f6 = 1.0f;
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        imageView.setAlpha(f);
        if (z2) {
            f2 = 1.0f;
        } else {
            f2 = 0.4f;
        }
        imageView.setScaleX(f2);
        if (z2) {
            f3 = 1.0f;
        } else {
            f3 = 0.4f;
        }
        imageView.setScaleY(f3);
        if (!z2) {
            f5 = 1.0f;
        }
        imageView2.setAlpha(f5);
        if (z2) {
            f4 = 0.4f;
        } else {
            f4 = 1.0f;
        }
        imageView2.setScaleX(f4);
        if (z2) {
            f6 = 0.4f;
        }
        imageView2.setScaleY(f6);
        vo voVar2 = ygbVar.d;
        if (z2) {
            if (TextUtils.isEmpty(j2dVar.site_name)) {
                str = j2dVar.title;
            } else {
                str = j2dVar.site_name;
            }
            voVar2.c(str, false, true);
            voVar.c(j2dVar.description, false, true);
        } else {
            voVar2.c(ygbVar.h, false, true);
            voVar.c(ygbVar.n, false, true);
        }
        ygbVar.f.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new ygb(context);
    }
}
