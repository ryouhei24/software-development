# [e]nigiwAI

## chatGPTに返答してもらうようにするやり方
src/main/resources/application.propertiesにある
openai.api.key=hogehoge
のhogehogeをGPTのAPIキーにして

src/main/webapp/src/router/index.tsで
@/components/chatbot/chat.vueを
@/components/chatbot/gpt_chat.vueに変えると
chatGPTが返答してくれるようになります
