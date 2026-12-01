package defpackage;

import android.graphics.RectF;
import android.os.SystemClock;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.b0;
public final class xi8 implements Runnable {
    public final byte a;
    public final Object b;

    public xi8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        FirebaseMessaging firebaseMessaging;
        Task task;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                yi8 yi8Var = (yi8) obj;
                if (yi8Var.c == 1) {
                    yi8Var.a.m0();
                    return;
                }
                return;
            case 1:
                ((jk8) obj).m--;
                return;
            case 2:
                ((bl8) obj).f();
                return;
            case 3:
                gl.F3(((jl8) obj).a);
                return;
            case 4:
                r69 r69Var = ((bp8) obj).G;
                r69Var.getAnimatedDrawable().I(0, true, false);
                r69Var.d();
                return;
            case 5:
                ((kp8) ((hp8) obj).c).y0();
                return;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new wg5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                return;
            case 7:
                rq8 rq8Var = (rq8) obj;
                int size = 1073741823 - (1073741823 % rq8Var.f3.size());
                a86 a86Var = rq8Var.g3;
                rq8Var.t3 = size;
                a86Var.g1(size, (rq8Var.getMeasuredHeight() - rq8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                rq8Var.F1(null, false);
                return;
            case 8:
                ((ggb) obj).r();
                return;
            case 9:
                ft8 ft8Var = (ft8) obj;
                m66 m66Var = ft8Var.f;
                if (ft8Var.b == 0) {
                    ft8Var.c = true;
                    m66Var.e(a66.ON_PAUSE);
                }
                if (ft8Var.a == 0 && ft8Var.c) {
                    m66Var.e(a66.ON_STOP);
                    ft8Var.d = true;
                    return;
                }
                return;
            case 10:
                RectF rectF = ProfileActivity.Z6;
                ((rt8) obj).a(0);
                return;
            case 11:
                pu8 pu8Var = (pu8) obj;
                pu8Var.G.getNotificationCenter().j(pu8Var.F);
                return;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) ((rt) obj).c;
                if (profileActivity.t5 != 1.0f) {
                    yu8 yu8Var = profileActivity.o0;
                    while (yu8Var.E0.k(i) != yu8Var.getRealCount() - 1) {
                        i++;
                    }
                    yu8Var.x(i, true);
                    return;
                }
                return;
            case 13:
                ProfileActivity profileActivity2 = ((rv8) obj).b;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity2.getMessagesController().r5(profileActivity2.e1, 0, true, new rp2(profileActivity2, true, (byte) 1));
                return;
            case 14:
                vv8 vv8Var = (vv8) obj;
                vv8Var.T0(vv8Var.getTabProgress());
                return;
            case 15:
                ((nw8) obj).c();
                return;
            case 16:
                ((cx8) obj).a();
                return;
            case 17:
                zw8 zw8Var = (zw8) obj;
                zw8Var.f.add(zw8Var.c);
                zw8Var.a();
                return;
            case 18:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 19:
                ((pz8) obj).invalidate();
                return;
            case 20:
                qz8 qz8Var = (qz8) obj;
                if (qz8Var.getParent() instanceof qb9) {
                    ((qb9) qz8Var.getParent()).getOnItemClickListener().c(RecyclerView.S(qz8Var), qz8Var);
                    return;
                } else {
                    qz8Var.callOnClick();
                    return;
                }
            case 21:
                ((pab) obj).e();
                return;
            case 22:
                int i2 = ProfileStoriesView.t0;
                gl.X3((ProfileStoriesView) obj);
                return;
            case 23:
                try {
                    q19 q19Var = ((p19) obj).b;
                    if (q19Var.getParent() instanceof ViewGroup) {
                        ((ViewGroup) q19Var.getParent()).removeView(q19Var);
                    }
                    q19Var.R.run();
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 24:
                x19 x19Var = (x19) obj;
                x19Var.a = true;
                int i3 = yfc.t0;
                int i4 = 0;
                boolean z = false;
                while (true) {
                    ArrayList arrayList = sja.v1;
                    if (i4 < arrayList.size()) {
                        rja rjaVar = (rja) arrayList.get(i4);
                        if (!rjaVar.c && SystemClock.elapsedRealtime() - rjaVar.e >= 120000) {
                            rjaVar.c = true;
                            ConnectionsManager.getInstance(i3).checkProxy(rjaVar.a, new u19(rjaVar, (byte) 1));
                            z = true;
                        }
                        i4++;
                    } else if (!z) {
                        x19Var.a = false;
                        x19Var.a();
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 25:
                b bVar = (b) obj;
                try {
                    sja.h = SystemClock.elapsedRealtime();
                    ik4.f(a.b);
                    synchronized (FirebaseMessaging.class) {
                        firebaseMessaging = FirebaseMessaging.getInstance(ik4.c());
                    }
                    if (firebaseMessaging.d.o()) {
                        task = Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
                    } else {
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        firebaseMessaging.g.execute(new nh4(firebaseMessaging, taskCompletionSource, (byte) 4));
                        task = taskCompletionSource.getTask();
                    }
                    task.addOnCompleteListener(new we8(bVar, (byte) 11));
                    return;
                } catch (Throwable th) {
                    zd4.g(th, true);
                    return;
                }
            case 26:
                ((wu0) obj).a(Boolean.FALSE);
                return;
            case 27:
                kr7.f(((o59) obj).a).k(122, new Object[0]);
                return;
            case 28:
                ((RLottieNative) obj).d();
                return;
            default:
                w89 w89Var = (w89) obj;
                w89Var.y0 = null;
                w89Var.g();
                v89 v89Var = w89Var.h0;
                if (v89Var != null) {
                    v89Var.r();
                    return;
                }
                return;
        }
    }
}
