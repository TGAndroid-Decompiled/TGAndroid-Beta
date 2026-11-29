package defpackage;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
public abstract class z46 {
    protected final d56 mLifecycleFragment;

    public z46(d56 d56Var) {
        this.mLifecycleFragment = d56Var;
    }

    public static d56 getFragment(y46 y46Var) {
        ncd ncdVar;
        nvd nvdVar;
        Activity activity = y46Var.a;
        if (activity instanceof mq4) {
            mq4 mq4Var = (mq4) activity;
            WeakHashMap weakHashMap = nvd.m0;
            nr4 u = mq4Var.u();
            WeakHashMap weakHashMap2 = nvd.m0;
            WeakReference weakReference = (WeakReference) weakHashMap2.get(mq4Var);
            if (weakReference != null && (nvdVar = (nvd) weakReference.get()) != null) {
                return nvdVar;
            }
            try {
                nvd nvdVar2 = (nvd) u.D("SLifecycleFragmentImpl");
                if (nvdVar2 == null || nvdVar2.x) {
                    nvdVar2 = new nvd();
                    ke0 ke0Var = new ke0(u);
                    ke0Var.f(0, nvdVar2, "SLifecycleFragmentImpl");
                    ke0Var.e(true, true);
                }
                weakHashMap2.put(mq4Var, new WeakReference(nvdVar2));
                return nvdVar2;
            } catch (ClassCastException e) {
                et3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
                return null;
            }
        }
        WeakHashMap weakHashMap3 = ncd.b;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(activity);
        if (weakReference2 != null && (ncdVar = (ncd) weakReference2.get()) != null) {
            return ncdVar;
        }
        try {
            ncd ncdVar2 = (ncd) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (ncdVar2 == null || ncdVar2.isRemoving()) {
                ncdVar2 = new ncd();
                activity.getFragmentManager().beginTransaction().add(ncdVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap3.put(activity, new WeakReference(ncdVar2));
            return ncdVar2;
        } catch (ClassCastException e2) {
            et3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        hze.h(e);
        return e;
    }

    public abstract void onStop();

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onCreate(Bundle bundle) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public static d56 getFragment(Activity activity) {
        return getFragment(new y46(activity));
    }

    public static d56 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
