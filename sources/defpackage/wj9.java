package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class wj9 extends Fragment {
    public static final int b = 0;
    public wl8 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final vj9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            vj9.a(activity);
        }

        @Override
        public void onActivityCreated(Activity activity, Bundle bundle) {
            activity.getClass();
        }

        @Override
        public void onActivityDestroyed(Activity activity) {
            activity.getClass();
        }

        @Override
        public void onActivityPaused(Activity activity) {
            activity.getClass();
        }

        @Override
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            activity.getClass();
            int i = wj9.b;
            uj9.a(activity, r86.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = wj9.b;
            uj9.a(activity, r86.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = wj9.b;
            uj9.a(activity, r86.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = wj9.b;
            uj9.a(activity, r86.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = wj9.b;
            uj9.a(activity, r86.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = wj9.b;
            uj9.a(activity, r86.ON_STOP);
        }

        @Override
        public void onActivityResumed(Activity activity) {
            activity.getClass();
        }

        @Override
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            activity.getClass();
            bundle.getClass();
        }

        @Override
        public void onActivityStarted(Activity activity) {
            activity.getClass();
        }

        @Override
        public void onActivityStopped(Activity activity) {
            activity.getClass();
        }
    }

    public final void a(r86 r86Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            uj9.a(activity, r86Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(r86.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(r86.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(r86.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        wl8 wl8Var = this.a;
        if (wl8Var != null) {
            ((rw8) wl8Var.b).a();
        }
        a(r86.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        wl8 wl8Var = this.a;
        if (wl8Var != null) {
            rw8 rw8Var = (rw8) wl8Var.b;
            int i = rw8Var.a + 1;
            rw8Var.a = i;
            if (i == 1 && rw8Var.d) {
                rw8Var.f.e(r86.ON_START);
                rw8Var.d = false;
            }
        }
        a(r86.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(r86.ON_STOP);
    }
}
