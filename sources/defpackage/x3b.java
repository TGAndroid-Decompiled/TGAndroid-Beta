package defpackage;
public final class x3b implements zkc {
    public final byte a = 0;
    public final boolean[] b;
    public final zkc c;
    public final glc d;

    public x3b(glc glcVar, boolean[] zArr, zkc zkcVar) {
        this.d = glcVar;
        this.b = zArr;
        this.c = zkcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        glc glcVar = this.d;
        zkc zkcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (glcVar != null) {
                    glcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                zkcVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                zkcVar.a(str, l);
                if (glcVar != null) {
                    glcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public x3b(boolean[] zArr, zkc zkcVar, glc glcVar) {
        this.b = zArr;
        this.c = zkcVar;
        this.d = glcVar;
    }
}
