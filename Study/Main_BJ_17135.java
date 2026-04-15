import java.util.*;
import java.io.*;

public class Main_BJ_17135 {
    static int N,M,D,ans;
    static boolean[] gunsu;
    static int[][] board;
    static int[][] copyboard(int[][] board){
        int [][] tmp = new int[N][M];
        for (int i = 0; i <N-1 ; i++) {
            tmp[i+1]=board[i].clone();
        }
        Arrays.fill(tmp[0],0);
        return  tmp;
    }
    static class target implements Comparable<target>{
        int r,c,dist;

        public target(int r,int c, int dist) {
            this.c = c;
            this.r = r;
            this.dist = dist;
        }

        @Override
        public int compareTo(target o) {
            if(this.dist==o.dist){
                return  this.c-o.c;
            }
            return this.dist-o.dist;
        }
    }
    public static void main(String[] args) throws Exception{
       BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
       StringTokenizer st =new StringTokenizer(br.readLine());
       N = Integer.parseInt(st.nextToken());
       M = Integer.parseInt(st.nextToken());
       D =Integer.parseInt(st.nextToken());
       ans=0;
       board = new int[N][M];
       gunsu = new boolean[M];
        for (int i = 0; i <N ; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j <M ; j++) {
                board[i][j]=Integer.parseInt(st.nextToken());
            }
        }
        dfs(0,0);
        System.out.println(ans);


    }
    static void dfs(int cnt,int idx){
        if(cnt==3){
            int [][] tmp = new int[N][M];
            for (int i = 0; i <N ; i++) {
                tmp[i]=board[i].clone();
            }
            //죽이기 실행
            kill(tmp);
            return;
        }
        for(int i= idx;i<M;i++){
            gunsu[i]=true;
            dfs(cnt+1,i+1);
            gunsu[i]=false;
        }
    }
    static void kill(int[][] board){
        int killcnt=0;
        for (int i = 0; i <N ; i++) { //턴계산
            Set<target> targets = new HashSet<>();//겹쳐도 그냥 하나로 보이도록
            for (int j = 0; j <M ; j++) {
                if(gunsu[j]) {// 궁수 위치에 대해
                    //적  찾기
                    PriorityQueue<target>pq = new PriorityQueue<>();
                    for (int k = 0; k <N ; k++) {
                        for (int l = 0; l <M ; l++) {
                            if(board[k][l]==1){
                                int dist = Math.abs(N-k)+Math.abs(j-l);
                                if(dist<=D){
                                    pq.offer(new target(k,l,dist));
                                }
                            }

                        }

                    }
                    if(!pq.isEmpty()){
                        targets.add(pq.poll());
                    }

                }
            }
           for(target T : targets){
               if(board[T.r][T.c]==1){
                   killcnt++;
                   board[T.r][T.c]=0;
               }
           }
           board = copyboard(board);
        }
        ans = Math.max(ans,killcnt);
    }
}
