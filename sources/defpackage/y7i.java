package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class y7i {
    public static Context a;
    public static hzg b;

    public static hzg a(Context context) {
        Class cls;
        Class cls2;
        hzg hzgVar;
        ryh.h(context);
        Log.d("y7i", "preferredRenderer: null");
        hzg hzgVar2 = b;
        if (hzgVar2 == null) {
            int i = p85.e;
            int c = p85.c(context, 13400000);
            if (c == 0) {
                Log.i("y7i", "Making Creator dynamically");
                ClassLoader classLoader = b(context).getClassLoader();
                try {
                    ryh.h(classLoader);
                    try {
                        try {
                            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl").newInstance();
                            if (iBinder == null) {
                                hzgVar = 0;
                            } else {
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                                if (queryLocalInterface instanceof hzg) {
                                    hzgVar = (hzg) queryLocalInterface;
                                } else {
                                    hzgVar = new i5g(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                                }
                            }
                            b = hzgVar;
                            try {
                                Context b2 = b(context);
                                b2.getClass();
                                u08 u08Var = new u08(b2.getResources());
                                Parcel R = hzgVar.R();
                                smg.c(R, u08Var);
                                R.writeInt(12451000);
                                hzgVar.V(R, 6);
                                return b;
                            } catch (RemoteException e) {
                                i3g.k(e);
                                return null;
                            }
                        } catch (InstantiationException unused) {
                            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls2.getName()));
                        }
                    } catch (IllegalAccessException unused2) {
                        throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()));
                    }
                } catch (ClassNotFoundException unused3) {
                    rfe.b("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
                    return null;
                }
            }
            throw new o85(c);
        }
        return hzgVar2;
    }

    public static Context b(Context context) {
        Context context2;
        Context context3 = a;
        if (context3 == null) {
            context.getApplicationContext();
            try {
                context2 = lw3.c(context, lw3.b, "com.google.android.gms.maps_dynamite").a;
            } catch (Exception e) {
                try {
                    if (!"com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                        try {
                            Log.d("y7i", "Attempting to load maps_dynamite again.");
                            context2 = lw3.c(context, lw3.b, "com.google.android.gms.maps_dynamite").a;
                        } catch (Exception e2) {
                            Log.e("y7i", "Failed to load maps module, use pre-Chimera", e2);
                            int i = p85.e;
                            context2 = context.createPackageContext("com.google.android.gms", 3);
                        }
                    } else {
                        Log.e("y7i", "Failed to load maps module, use pre-Chimera", e);
                        int i2 = p85.e;
                        context2 = context.createPackageContext("com.google.android.gms", 3);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    context2 = null;
                }
            }
            a = context2;
            return context2;
        }
        return context3;
    }
}
