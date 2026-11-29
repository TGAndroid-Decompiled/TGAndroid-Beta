package org.telegram.messenger;

import android.content.Intent;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.support.JobIntentService;
public class KeepAliveJob extends JobIntentService {
    public static volatile CountDownLatch a;
    public static volatile boolean b;
    public static final Object c = new Object();
    public static final qn3 d = new qn3((byte) 18);

    public static void a() {
        synchronized (c) {
            if (a != null) {
                if (f21.a) {
                    fd4.b("finish keep-alive job");
                }
                a.countDown();
            }
            if (b) {
                if (f21.a) {
                    fd4.b("finish queued keep-alive job");
                }
                b = false;
            }
        }
    }

    @Override
    public final void onHandleWork(Intent intent) {
        synchronized (c) {
            if (!b) {
                return;
            }
            a = new CountDownLatch(1);
            if (f21.a) {
                fd4.b("started keep-alive job");
            }
            Utilities.e.d(d, 60000L);
            try {
                a.await();
            } catch (Throwable unused) {
            }
            Utilities.e.a(d);
            synchronized (c) {
                a = null;
            }
            if (f21.a) {
                fd4.b("ended keep-alive job");
            }
        }
    }
}
