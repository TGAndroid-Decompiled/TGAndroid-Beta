package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class xt8 extends v44 {
    final zt8 this$0;

    public static final class a extends v44 {
        final zt8 this$0;

        public a(zt8 zt8Var) {
            this.this$0 = zt8Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            zt8 zt8Var = this.this$0;
            int i = zt8Var.a + 1;
            zt8Var.a = i;
            if (i == 1 && zt8Var.d) {
                zt8Var.f.e(w66.ON_START);
                zt8Var.d = false;
            }
        }
    }

    public xt8(zt8 zt8Var) {
        this.this$0 = zt8Var;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = bh9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((bh9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        zt8 zt8Var = this.this$0;
        int i = zt8Var.b - 1;
        zt8Var.b = i;
        if (i == 0) {
            Handler handler = zt8Var.e;
            handler.getClass();
            handler.postDelayed(zt8Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        wt8.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        zt8 zt8Var = this.this$0;
        int i = zt8Var.a - 1;
        zt8Var.a = i;
        if (i == 0 && zt8Var.c) {
            zt8Var.f.e(w66.ON_STOP);
            zt8Var.d = true;
        }
    }
}
