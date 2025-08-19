public class Options {
    String opts;

    public Options(String opts) {
        this.opts = opts;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null) return false;
        if (!(o instanceof Options)) return false;
        Options other = (Options) o;
        if (opts == null) return other.opts == null;
        return opts.equals(other.opts);
    }
}