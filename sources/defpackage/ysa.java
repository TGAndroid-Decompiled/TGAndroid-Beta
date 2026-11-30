package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public final class ysa extends wsa {
    public final long a;
    public final long b;
    public final List c;

    public ysa(long j, long j2, List list) {
        this.a = j;
        this.b = j2;
        this.c = DesugarCollections.unmodifiableList(list);
    }

    @Override
    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
        sb.append(this.a);
        sb.append(", programSplicePlaybackPositionUs= ");
        return uv6.q(sb, this.b, " }");
    }
}
