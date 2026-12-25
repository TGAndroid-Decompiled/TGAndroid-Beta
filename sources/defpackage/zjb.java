package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_stats_loadAsyncGraph;
public final class zjb {
    public boolean a;
    public String b;
    public long c;
    public sn1 d;
    public sn1 e;
    public String f;
    public String g;
    public boolean h;
    public final byte i;
    public final String j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;

    public zjb(String str, int i) {
        this.j = str;
        this.i = i;
    }

    public final void a(int i, int i2, int i3, uwc uwcVar) {
        if (!this.k) {
            this.k = true;
            TLMethod_stats_loadAsyncGraph tLMethod_stats_loadAsyncGraph = new TLMethod_stats_loadAsyncGraph();
            tLMethod_stats_loadAsyncGraph.token = this.f;
            ConnectionsManager.getInstance(i).bindRequestToGuid(ConnectionsManager.getInstance(i).sendRequest(tLMethod_stats_loadAsyncGraph, new g3b(this, uwcVar, (byte) 7), null, null, 0, i3, 1, true), i2);
        }
    }
}
