package defpackage;

import org.telegram.tgnet.TLObject;
public abstract class zbi {
    public static boolean a(xxc xxcVar) {
        long j = xxcVar.amount;
        if (j == 0) {
            if (xxcVar.nanos >= 0) {
                return false;
            }
            return true;
        } else if (j >= 0) {
            return false;
        } else {
            return true;
        }
    }

    public static yxc b(long j) {
        ?? tLObject = new TLObject();
        tLObject.amount = j;
        return tLObject;
    }

    public static boolean c(xxc xxcVar) {
        long j = xxcVar.amount;
        if (j == 0) {
            if (xxcVar.nanos <= 0) {
                return false;
            }
            return true;
        } else if (j <= 0) {
            return false;
        } else {
            return true;
        }
    }

    public static double d(xxc xxcVar) {
        return (xxcVar.nanos / 1.0E9d) + xxcVar.amount;
    }
}
