package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class xj9 extends Fragment {
    public static final int b = 0;
    public mk4 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final wj9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            wj9.a(activity);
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
            int i = xj9.b;
            vj9.a(activity, t96.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = xj9.b;
            vj9.a(activity, t96.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = xj9.b;
            vj9.a(activity, t96.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = xj9.b;
            vj9.a(activity, t96.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = xj9.b;
            vj9.a(activity, t96.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = xj9.b;
            vj9.a(activity, t96.ON_STOP);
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

    public final void a(t96 t96Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            vj9.a(activity, t96Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(t96.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(t96.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(t96.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        mk4 mk4Var = this.a;
        if (mk4Var != null) {
            ((cx8) mk4Var.a).a();
        }
        a(t96.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        mk4 mk4Var = this.a;
        if (mk4Var != null) {
            cx8 cx8Var = (cx8) mk4Var.a;
            int i = cx8Var.a + 1;
            cx8Var.a = i;
            if (i == 1 && cx8Var.d) {
                cx8Var.f.e(t96.ON_START);
                cx8Var.d = false;
            }
        }
        a(t96.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(t96.ON_STOP);
    }
}
