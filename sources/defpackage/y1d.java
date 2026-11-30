package defpackage;
public final class y1d extends bo {
    public final byte e;

    public y1d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !z1d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = w1d.a;
                if (z1d.b.b()) {
                    return a2d.a.getStatics().isMultiProcessEnabled();
                }
                n1d.c("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!z1d.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
