package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class xv extends View {
    public final gn5 a;
    public final vx b;
    public final yv c;

    public xv(yv yvVar, Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.c = yvVar;
        this.a = gn5Var;
        this.b = vxVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        yv yvVar = this.c;
        if (yvVar.c != null) {
            canvas.save();
            o.s(this.a, canvas, yvVar, 0);
            yvVar.c.d(canvas, this);
            canvas.restore();
            yvVar.c.s = (int) getX();
            yvVar.c.w = (int) getY();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        yv yvVar = this.c;
        TL_iv.pageBlockPreformatted pageblockpreformatted = yvVar.f;
        int i4 = 1;
        if (pageblockpreformatted != null) {
            CharSequence charSequence = yvVar.h;
            vx vxVar = this.b;
            gn5 gn5Var = this.a;
            if (charSequence == null) {
                TL_iv.RichText richText = pageblockpreformatted.text;
                int M = ul.M(5000.0f);
                HashSet hashSet = o.d1;
                CharSequence z = o.z(gn5Var, vxVar.F, this, richText, richText, pageblockpreformatted, M);
                yvVar.h = z;
                TL_iv.pageBlockPreformatted pageblockpreformatted2 = yvVar.f;
                boolean z2 = pageblockpreformatted2.diff;
                String str = pageblockpreformatted2.language;
                if (z2) {
                    yvVar.h = yvVar.a(z, str);
                } else if (!TextUtils.isEmpty(str)) {
                    yvVar.h = hm2.b(yvVar.h, yvVar.f.language);
                }
            }
            tw m = o.m(gn5Var, this, yvVar.h, null, ul.M(5000.0f), 0, yvVar.f, vxVar);
            yvVar.c = m;
            if (m != null) {
                i3 = m.d.getHeight();
                int lineCount = yvVar.c.d.getLineCount();
                int i5 = 1;
                for (int i6 = 0; i6 < lineCount; i6++) {
                    i5 = Math.max((int) Math.ceil(yvVar.c.d.getLineWidth(i6)), i5);
                }
                if (yvVar.f.diff && (staticLayout2 = yvVar.c.d) != null) {
                    i5 = Math.max((int) Math.ceil(staticLayout2.getPaint().measureText("m") * yvVar.f.diffColumns), i5);
                }
                yvVar.r = 0;
                if (yvVar.f.continuesNext && (staticLayout = yvVar.c.d) != null && staticLayout.getLineCount() > 1) {
                    StaticLayout staticLayout3 = yvVar.c.d;
                    int lineCount2 = staticLayout3.getLineCount() - 1;
                    int max = Math.max(0, (staticLayout3.getLineBottom(0) - staticLayout3.getLineTop(0)) - (staticLayout3.getLineBottom(lineCount2) - staticLayout3.getLineTop(lineCount2)));
                    yvVar.r = max;
                    i3 += max;
                }
                i4 = i5;
            } else {
                i3 = 0;
            }
        } else {
            i3 = 1;
        }
        setMeasuredDimension(ul.M(32.0f) + i4, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yv yvVar = this.c;
        if (!o.i(this.a, this.b, motionEvent, yvVar, yvVar.c, 0, 0) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
