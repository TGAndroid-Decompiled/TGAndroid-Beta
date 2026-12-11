package defpackage;
public final class z7d extends cp {
    public final byte e;

    public z7d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !a8d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = x7d.a;
                if (a8d.b.b()) {
                    return b8d.a.getStatics().isMultiProcessEnabled();
                }
                odc.f("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (!a8d.a("MULTI_PROFILE")) {
                    return false;
                }
                return super.b();
        }
    }
}
