package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
public final class xk0 {
    public final wk0 a;
    public final BiometricManager b;
    public final f63 c;

    public xk0(wk0 wk0Var) {
        BiometricManager biometricManager;
        Context context = wk0Var.a;
        this.a = wk0Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            biometricManager = uk0.b(context);
        } else {
            biometricManager = null;
        }
        this.b = biometricManager;
        this.c = i <= 29 ? new f63(context) : null;
    }

    public final int a(int i) {
        boolean b;
        boolean b2;
        BiometricPrompt.CryptoObject b3;
        boolean b4;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = 1;
        if (i2 >= 30) {
            BiometricManager biometricManager = this.b;
            if (biometricManager == null) {
                Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                return 1;
            }
            return vk0.a(biometricManager, i);
        } else if (!a2h.c(i)) {
            return -2;
        } else {
            if (i != 0) {
                wk0 wk0Var = this.a;
                Context context = wk0Var.a;
                if (f16.a(context) != null) {
                    int i4 = 0;
                    if (a2h.b(i)) {
                        KeyguardManager a = f16.a(context);
                        if (a == null) {
                            b4 = false;
                        } else {
                            b4 = f16.b(a);
                        }
                        if (b4) {
                            return 0;
                        }
                        return 11;
                    } else if (i2 == 29) {
                        if ((i & 255) == 255) {
                            BiometricManager biometricManager2 = this.b;
                            if (biometricManager2 == null) {
                                Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                                return 1;
                            }
                            return uk0.a(biometricManager2);
                        }
                        Method c = uk0.c();
                        if (c != null && (b3 = trh.b(trh.a())) != null) {
                            try {
                                Object invoke = c.invoke(this.b, b3);
                                if (invoke instanceof Integer) {
                                    return ((Integer) invoke).intValue();
                                }
                                Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                            }
                        }
                        BiometricManager biometricManager3 = this.b;
                        if (biometricManager3 == null) {
                            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                        } else {
                            i3 = uk0.a(biometricManager3);
                        }
                        String str = Build.MODEL;
                        if (Build.VERSION.SDK_INT < 30 && str != null) {
                            for (String str2 : context.getResources().getStringArray(2130903041)) {
                                if (str.equals(str2)) {
                                    return i3;
                                }
                            }
                        }
                        if (i3 == 0) {
                            KeyguardManager a2 = f16.a(wk0Var.a);
                            if (a2 == null) {
                                b2 = false;
                            } else {
                                b2 = f16.b(a2);
                            }
                            if (!b2) {
                                i4 = b();
                            } else if (b() != 0) {
                                i4 = -1;
                            }
                            return i4;
                        }
                        return i3;
                    } else if (i2 == 28) {
                        if (context == null || context.getPackageManager() == null || !u08.a(context.getPackageManager())) {
                            return 12;
                        }
                        KeyguardManager a3 = f16.a(wk0Var.a);
                        if (a3 == null) {
                            b = false;
                        } else {
                            b = f16.b(a3);
                        }
                        if (!b) {
                            return b();
                        }
                        if (b() == 0) {
                            return 0;
                        }
                        return -1;
                    } else {
                        return b();
                    }
                }
            }
            return 12;
        }
    }

    public final int b() {
        f63 f63Var = this.c;
        if (f63Var == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = f63Var.a;
        FingerprintManager c = lk4.c(context);
        if (c != null && lk4.e(c)) {
            FingerprintManager c2 = lk4.c(context);
            if (c2 != null && lk4.d(c2)) {
                return 0;
            }
            return 11;
        }
        return 12;
    }
}
