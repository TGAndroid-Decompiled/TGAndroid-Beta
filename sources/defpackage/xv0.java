package defpackage;

import android.view.View;
import android.webkit.WebView;
public final class xv0 implements View.OnLongClickListener {
    public final lw0 a;

    public xv0(lw0 lw0Var) {
        this.a = lw0Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            pl.e3(new Runnable(this) {
                public final xv0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.vv0.run():void");
                }
            });
            return true;
        } else if (hitTestResult.getType() != 5) {
            return false;
        } else {
            final String extra2 = hitTestResult.getExtra();
            pl.e3(new Runnable(this) {
                public final xv0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.vv0.run():void");
                }
            });
            return true;
        }
    }
}
