package defpackage;

import android.view.View;
import android.webkit.WebView;
public final class wv0 implements View.OnLongClickListener {
    public final kw0 a;

    public wv0(kw0 kw0Var) {
        this.a = kw0Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            ol.d3(new Runnable(this) {
                public final wv0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.uv0.run():void");
                }
            });
            return true;
        } else if (hitTestResult.getType() != 5) {
            return false;
        } else {
            final String extra2 = hitTestResult.getExtra();
            ol.d3(new Runnable(this) {
                public final wv0 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.uv0.run():void");
                }
            });
            return true;
        }
    }
}
