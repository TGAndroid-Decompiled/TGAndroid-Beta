package defpackage;
public final class yu7 {
    public final long a;
    public final trc b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public String i;
    public boolean j;
    public boolean k;

    public yu7(trc trcVar) {
        long j = uhg.b;
        uhg.b = 1 + j;
        this.a = j;
        this.b = trcVar;
        String str = trcVar.title;
        this.c = str == null ? "" : str;
        String str2 = trcVar.message;
        this.d = str2 == null ? "" : str2;
        String str3 = trcVar.button_text;
        this.e = str3 != null ? str3 : "";
        this.f = trcVar.url;
        this.g = trcVar.sponsor_info;
        this.h = trcVar.additional_info;
    }
}
