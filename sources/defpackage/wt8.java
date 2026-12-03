package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class wt8 extends u44 {
    final yt8 this$0;

    public static final class a extends u44 {
        final yt8 this$0;

        public a(yt8 yt8Var) {
            this.this$0 = yt8Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            yt8 yt8Var = this.this$0;
            int i = yt8Var.a + 1;
            yt8Var.a = i;
            if (i == 1 && yt8Var.d) {
                yt8Var.f.e(u66.ON_START);
                yt8Var.d = false;
            }
        }
    }

    public wt8(yt8 yt8Var) {
        this.this$0 = yt8Var;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = ah9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((ah9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        yt8 yt8Var = this.this$0;
        int i = yt8Var.b - 1;
        yt8Var.b = i;
        if (i == 0) {
            Handler handler = yt8Var.e;
            handler.getClass();
            handler.postDelayed(yt8Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        vt8.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        yt8 yt8Var = this.this$0;
        int i = yt8Var.a - 1;
        yt8Var.a = i;
        if (i == 0 && yt8Var.c) {
            yt8Var.f.e(u66.ON_STOP);
            yt8Var.d = true;
        }
    }
}
