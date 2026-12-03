package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Handler;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
public final class wg3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public wg3(AssetManager assetManager, Executor executor, vz8 vz8Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = vz8Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = wnd.e;
                    break;
                case 26:
                    bArr = wnd.d;
                    break;
                case 27:
                    bArr = wnd.c;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = wnd.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = wnd.a;
                    break;
            }
        }
        this.d = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                ((vz8) this.c).D();
                return null;
            }
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new ke4(this, i, serializable, (byte) 1));
    }

    public final void c() {
        boolean f;
        int i;
        j35 j35Var = (j35) this.c;
        PackageManager packageManager = (PackageManager) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        if (this.a) {
            ArrayList arrayList2 = new ArrayList();
            if (Build.VERSION.SDK_INT >= 30) {
                Intent intent = new Intent("android.media.MediaRoute2ProviderService");
                ArrayList arrayList3 = new ArrayList();
                for (ResolveInfo resolveInfo : packageManager.queryIntentServices(intent, 0)) {
                    arrayList3.add(resolveInfo.serviceInfo);
                }
                arrayList2 = arrayList3;
            }
            int i2 = 0;
            for (ResolveInfo resolveInfo2 : packageManager.queryIntentServices(new Intent("android.media.MediaRouteProviderService"), 0)) {
                ServiceInfo serviceInfo = resolveInfo2.serviceInfo;
                if (serviceInfo != null) {
                    if (h07.c == null) {
                        f = false;
                    } else {
                        f = h07.c().f();
                    }
                    if (f && !arrayList2.isEmpty()) {
                        int size = arrayList2.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj = arrayList2.get(i3);
                            i3++;
                            ServiceInfo serviceInfo2 = (ServiceInfo) obj;
                            if (!serviceInfo.packageName.equals(serviceInfo2.packageName) || !serviceInfo.name.equals(serviceInfo2.name)) {
                            }
                        }
                    }
                    String str = serviceInfo.packageName;
                    String str2 = serviceInfo.name;
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            ComponentName componentName = ((oe9) arrayList.get(i4)).r;
                            if (componentName.getPackageName().equals(str) && componentName.getClassName().equals(str2)) {
                                break;
                            }
                            i4++;
                        } else {
                            i4 = -1;
                            break;
                        }
                    }
                    if (i4 < 0) {
                        oe9 oe9Var = new oe9((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        oe9Var.G = new h48(this, oe9Var);
                        if (!oe9Var.x) {
                            oe9Var.x = true;
                            oe9Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, oe9Var);
                        j35Var.a(oe9Var, false);
                    } else if (i4 >= i2) {
                        oe9 oe9Var2 = (oe9) arrayList.get(i4);
                        if (!oe9Var2.x) {
                            oe9Var2.x = true;
                            oe9Var2.r();
                        }
                        if (oe9Var2.E == null && oe9Var2.x && (((cz6) oe9Var2.h) != null || !oe9Var2.w.isEmpty())) {
                            oe9Var2.q();
                            oe9Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    oe9 oe9Var3 = (oe9) arrayList.get(size3);
                    e07 d = j35Var.d(oe9Var3);
                    if (d != null) {
                        oe9Var3.getClass();
                        h07.b();
                        oe9Var3.f = null;
                        oe9Var3.h(null);
                        j35Var.m(d, null);
                        j35Var.a.b(514, d);
                        j35Var.l.remove(d);
                    }
                    arrayList.remove(oe9Var3);
                    oe9Var3.G = null;
                    if (oe9Var3.x) {
                        oe9Var3.x = false;
                        oe9Var3.r();
                    }
                }
            }
        }
    }

    public wg3(Context context, j35 j35Var) {
        this.f = new ArrayList();
        this.g = new hk(this, (byte) 11);
        this.h = new y87(this, (byte) 17);
        this.b = context;
        this.c = j35Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
