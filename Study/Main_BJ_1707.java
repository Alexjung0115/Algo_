import java.util.*;
import java.io.*;
public class Main_BJ_1707 {
    //color : 0  미방문 1/ -1 둘 중 하나
    static List<Integer>[] graph;
    static boolean dfs(int node, int c, int[] color){
        color[node]=c;
        for(int next: graph[node]){
            if(color[next]==0){ //미 방문시
                if(!dfs(next,-c,color))return false;
            } else if (color[next]==c) { //방문했는데, 색갈 독같으면,
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
        int T= Integer.parseInt(br.readLine());
        for (int i = 0; i <T ; i++) {
            StringTokenizer st =new StringTokenizer(br.readLine());
            int V = Integer.parseInt(st.nextToken());
            int E = Integer.parseInt(st.nextToken());
            graph = new ArrayList[V+1];
            for (int j = 1; j <=V ; j++) {
                graph[j]= new ArrayList<>();
            }
            for (int j = 0; j <E ; j++) {
                st =new StringTokenizer(br.readLine());
                int v1 = Integer.parseInt(st.nextToken());
                int v2 = Integer.parseInt(st.nextToken());
                graph[v1].add(v2);
                graph[v2].add(v1);
            }
            boolean bi=true;
            int [] color =new int[V+1];
            for (int j = 1; j <=V; j++) {
                if(color[j]==0){
                    if(!dfs(j,1,color)){
                        bi=false;
                        break;
                    }
                }
            }

            System.out.println(bi?"YES":"NO");


        }
    }
}
