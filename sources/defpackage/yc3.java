package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
public final class yc3 extends aje {
    @Override
    public final Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
